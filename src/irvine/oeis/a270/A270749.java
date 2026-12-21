package irvine.oeis.a270;

import irvine.math.cr.CR;

/**
 * A270749 (r,1)-greedy sequence, where r(k) = k/log(k+1).
 * @author Gregory Morse
 */
public class A270749 extends A270746 {

  /** Construct the sequence. */
  public A270749() {
    super(n -> CR.valueOf(n).divide(CR.valueOf(n + 1).log()));
  }
}
