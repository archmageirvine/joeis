package irvine.oeis.a174;

import irvine.oeis.a000.A000040;
import irvine.oeis.triangle.DivisorRows;

/**
 * A174843 Irregular triangle in which row n lists the divisors of prime(n)-1.
 * @author Gregory Morse
 */
public class A174843 extends DivisorRows {

  /** Construct the sequence. */
  public A174843() {
    super(1, new A000040(), p -> divisors(p.subtract(1)));
  }
}
