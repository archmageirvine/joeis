package irvine.oeis.a235;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A235204 Number of integer lattice points inside the square ABCD with side length n&gt;0 with A(0|0), B(n*sqrt(2)/2| n*sqrt(2)/2), C(0| n*sqrt(2)) and D(-n*sqrt(2)/2| n*sqrt(2)/2).
 * @author Gregory Morse
 */
public class A235204 extends LambdaSequence {

  /** Construct the sequence. */
  public A235204() {
    super(1, n -> Z.valueOf(n).square().multiply2().sqrt().add(1).square().add(1).divide2());
  }
}
