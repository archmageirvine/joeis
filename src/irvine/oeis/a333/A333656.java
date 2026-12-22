package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A333656 Numbers having at least one 5 in their representation in base 6.
 * @author Gregory Morse
 */
public class A333656 extends FilterSequence {

  /** Construct the sequence. */
  public A333656() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Z.valueOf(n.toString(6).chars().filter(_digit -> _digit == Character.forDigit(5, 6)).count())
        .compareTo(Z.valueOf(0)) > 0);
  }
}
