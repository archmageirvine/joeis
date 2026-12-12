package irvine.oeis.a257;

import irvine.oeis.CoprimeSpiral;

/**
 * A257330 Construct spiral of numbers on square grid as in Comments; sequence gives terms along the "3" arm.
 * @author Gregory Morse
 */
public class A257330 extends CoprimeSpiral {

  /** Construct the sequence. */
  public A257330() {
    super(true, Distinct.GLOBAL, 1);
  }
}
