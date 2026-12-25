package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTriangle;

/**
 * A362359 Triangle T read by rows, obtained from the array A for the solutions of the Monkey and Coconuts Problem (s sailors and one coconut to the monkey).
 * @author Gregory Morse
 */
public class A362359 extends BoundedLambdaTriangle {

  /** Construct the sequence. */
  public A362359() {
    super(1, 1, 1, (n, k) -> Z.valueOf(n).subtract(k).add(1).multiply(Z.valueOf(k).pow(Z.valueOf(k).add(1))).subtract(Z.valueOf(k).subtract(1)));
  }
}
