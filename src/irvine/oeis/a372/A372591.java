package irvine.oeis.a372;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A372591 Numbers whose binary weight (A000120) plus bigomega (A001222) is even.
 * @author Gregory Morse
 */
public class A372591 extends FilterSequence {

  /** Construct the sequence. */
  public A372591() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).add(n.toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count()).isEven());
  }
}
