package irvine.oeis.a257;

import irvine.oeis.CoprimeSpiral;

/**
 * A257326 Construct spiral of numbers on square grid as in Comments; sequence gives terms along the "3" arm.
 * @author Gregory Morse
 */
public class A257326 extends CoprimeSpiral {

  /** Construct the sequence. */
  public A257326() {
    super(true, Distinct.ARM, 1);
  }
}
