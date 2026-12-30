package irvine.oeis.a206;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.a006.A006995;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A206923 Number of bisections of the n-th binary palindrome bit pattern until the result is not palindromic.
 * @author Gregory Morse
 */
public class A206923 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A206923() {
    super(1, new A006995(), t -> {
      int count = 1;
      Z v = t;
      while (v.bitLength() > 1) {
        v = v.shiftRight(v.bitLength() / 2);
        if (!Predicates.PALINDROME.is(2, v)) {
          break;
        }
        ++count;
      }
      return Z.valueOf(count);
    });
  }
}
