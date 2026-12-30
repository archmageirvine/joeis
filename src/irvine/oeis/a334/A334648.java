package irvine.oeis.a334;

import irvine.oeis.base.DyckPathDownSteps;

/**
 * A334648 a(n) is the total number of down steps between the second and third up steps in all 3_1-Dyck paths of length 4*n.
 * @author Gregory Morse
 */
public class A334648 extends DyckPathDownSteps {

  /** Construct the sequence. */
  public A334648() {
    super(3, 1, 2);
  }
}
