package irvine.oeis.a334;

import irvine.oeis.base.DyckPathDownSteps;

/**
 * A334647 a(n) is the total number of down steps between the first and second up steps in all 3_1-Dyck paths of length 4*n.
 * @author Gregory Morse
 */
public class A334647 extends DyckPathDownSteps {

  /** Construct the sequence. */
  public A334647() {
    super(3, 1, 1);
  }
}
