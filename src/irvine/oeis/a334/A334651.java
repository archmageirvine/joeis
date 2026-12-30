package irvine.oeis.a334;

import irvine.oeis.base.DyckPathDownSteps;

/**
 * A334651 a(n) is the total number of down steps between the first and second up steps in all 4_1-Dyck paths of length 5*n.
 * @author Gregory Morse
 */
public class A334651 extends DyckPathDownSteps {

  /** Construct the sequence. */
  public A334651() {
    super(4, 1, 1);
  }
}
