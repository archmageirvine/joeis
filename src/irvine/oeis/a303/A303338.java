package irvine.oeis.a303;

import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A303338 Number of ways to write n as x^2 + 2*y^2 + 3*2^z + 4^w with x,y,z,w nonnegative integers.
 * @author Gregory Morse
 */
public class A303338 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A303338() {
    super(1, k -> k.square(), k -> k.square().multiply(2), k -> Z.TWO.pow(k).multiply(3), k -> Z.FOUR.pow(k));
  }
}
