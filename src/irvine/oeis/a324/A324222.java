package irvine.oeis.a324;

import irvine.oeis.a305.A305668;

/**
 * A324222 a(n) is defined by the condition that the decimal expansion of Sum_{n&gt;0} 1/a(n)^n = 1/a(1)^1 + 1/a(2)^2 + 1/a(3)^3 + ... begins with the concatenation of these numbers; also a(1) = 3 and a(n) &gt; a(n-1).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A324222 extends A305668 {

  /** Construct the sequence. */
  public A324222() {
    super(3, false, true);
  }
}
