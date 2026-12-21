package irvine.oeis.a270;

import irvine.math.cr.CR;

/**
 * A270748 (r,1)-greedy sequence, where r(k) = 2/log(k+1).
 * @author Gregory Morse
 */
public class A270748 extends A270746 {

  /** Construct the sequence. */
  public A270748() {
    super(n -> CR.TWO.divide(CR.valueOf(n + 1).log()));
  }
}
