package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A359332 Numbers with arithmetic derivative which is a palindromic prime number (A002385).
 * @author Gregory Morse
 */
public class A359332 extends FilterSequence {

  /** Construct the sequence. */
  public A359332() {
    super(1, new A000027(), n -> {
      final Z d = Functions.ARD.z(n);
      return Predicates.PALINDROME.is(d) && d.isProbablePrime();
    });
  }
}
