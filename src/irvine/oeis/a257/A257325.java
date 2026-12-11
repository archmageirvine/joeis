package irvine.oeis.a257;

import irvine.oeis.CoprimeSpiral;

/**
 * A257325 Construct spiral of numbers on square grid as in Comments; sequence gives terms along the "2" arm.
 * @author Gregory Morse
 */
public class A257325 extends CoprimeSpiral {

  /** Construct the sequence. */
  public A257325() {
    super(true, Distinct.ARM, 0);
  }
}
