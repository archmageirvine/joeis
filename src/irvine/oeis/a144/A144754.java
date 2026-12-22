package irvine.oeis.a144;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A144754 Integers that have a prime number of 0's in their binary expansion.
 * @author Gregory Morse
 */
public class A144754 extends FilterSequence {

  /** Construct the sequence. */
  public A144754() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Z.valueOf(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(0,
        2)).count()).isProbablePrime());
  }
}
