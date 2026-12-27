package irvine.oeis.a130;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A130799 Triangle read by rows in which row n (n&gt;=3) lists the anti-divisors of n.
 * @author Gregory Morse
 */
public class A130799 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A130799() {
    super(3, 3, DivisorCompanionRows::antidivisors);
  }
}
