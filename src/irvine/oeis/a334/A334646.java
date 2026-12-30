package irvine.oeis.a334;

import irvine.oeis.base.DyckPathDownSteps;

/**
 * A334646 a(n) is the total number of down steps between the 3rd and 4th up steps in all 3-Dyck paths of length 4*n.
 * @author Gregory Morse
 */
public class A334646 extends DyckPathDownSteps {

  /** Construct the sequence. */
  public A334646() {
    super(3, 0, 3);
  }
}
