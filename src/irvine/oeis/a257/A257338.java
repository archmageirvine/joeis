package irvine.oeis.a257;

import irvine.oeis.CoprimeSpiral;

/**
 * A257338 Construct spiral of numbers on square grid as in Comments; sequence gives terms along the "5" arm.
 * @author Gregory Morse
 */
public class A257338 extends CoprimeSpiral {

  /** Construct the sequence. */
  public A257338() {
    super(false, Distinct.GLOBAL, 3);
  }
}
