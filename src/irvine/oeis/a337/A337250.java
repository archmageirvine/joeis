package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A337250 Numbers having at least one 3 in their representation in base 4.
 * @author Gregory Morse
 */
public class A337250 extends FilterSequence {

  /** Construct the sequence. */
  public A337250() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Z.valueOf(n.toString(4).chars().filter(_digit -> _digit == Character.forDigit(3, 4)).count())
        .compareTo(Z.valueOf(0)) > 0);
  }
}
