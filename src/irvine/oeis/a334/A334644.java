package irvine.oeis.a334;

import irvine.oeis.base.DyckPathDownSteps;

/**
 * A334644 a(n) is the total number of down steps between the third and fourth up steps in all 2_1-Dyck paths of length 3*n. A 2_1-Dyck path is a lattice path with steps (1, 2), (1, -1) that starts and ends at y = 0 and stays above the line y = -1.
 * @author Gregory Morse
 */
public class A334644 extends DyckPathDownSteps {

  /** Construct the sequence. */
  public A334644() {
    super(2, 1, 3);
  }
}
