package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A302983 Number of ways to write n as x^2 + 2*y^2 + 2^z + 3*2^w with x,y,z,w nonnegative integers.
 * @author Gregory Morse
 */
public class A302983 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A302983() {
    super(1, k -> k.square(), k -> k.square().multiply(2), k -> Z.TWO.pow(k), k -> Z.TWO.pow(k).multiply(3));
  }
}
