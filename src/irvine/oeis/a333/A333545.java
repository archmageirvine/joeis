package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a217.A217287;

/**
 * A333545 Indices k such that A217287(k) &lt; A061836(k).
 * @author Gregory Morse
 */
public class A333545 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A333545() {
    super(1, 1, new A217287(), (n, k) -> {
      // No earlier n+j can divide j!, since it has a prime factor exceeding j.
      return !Functions.FACTORIAL.z(k).mod(k.add(n)).isZero();
    });
  }
}
