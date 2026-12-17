package irvine.oeis.a302;

import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A302982 Number of ways to write n as x^2 + 5*y^2 + 2^z + 3*2^w with x,y,z,w nonnegative integers.
 * @author Gregory Morse
 */
public class A302982 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A302982() {
    super(1, k -> k.square(), k -> k.square().multiply(5), k -> Z.TWO.pow(k), k -> Z.TWO.pow(k).multiply(3));
  }
}
