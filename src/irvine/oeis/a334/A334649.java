package irvine.oeis.a334;

import irvine.oeis.base.DyckPathDownSteps;

/**
 * A334649 a(n) is the total number of down steps between the third and fourth up steps in all 3_1-Dyck paths of length 4*n.
 * @author Gregory Morse
 */
public class A334649 extends DyckPathDownSteps {

  /** Construct the sequence. */
  public A334649() {
    super(3, 1, 3);
  }
}
