package irvine.oeis.a334;

import irvine.oeis.base.DyckPathDownSteps;

/**
 * A334645 a(n) is the total number of down steps between the 2nd and 3rd up steps in all 3-Dyck paths of length 4*n. A 3-Dyck path is a nonnegative lattice path with steps (1, 3), (1, -1) that starts and ends at y = 0.
 * @author Gregory Morse
 */
public class A334645 extends DyckPathDownSteps {

  /** Construct the sequence. */
  public A334645() {
    super(3, 0, 2);
  }
}
