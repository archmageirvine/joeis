package irvine.oeis.a334;

import irvine.oeis.base.DyckPathDownSteps;

/**
 * A334650 a(n) is the total number of down steps between the first and second up steps in all 3_2-Dyck paths of length 4*n.
 * @author Gregory Morse
 */
public class A334650 extends DyckPathDownSteps {

  /** Construct the sequence. */
  public A334650() {
    super(3, 2, 1);
  }
}
