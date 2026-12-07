package irvine.oeis.a087;

import irvine.math.z.Z;

/**
 * A087590 a(1) = 9, a(n) = smallest square beginning with the digit reversal of a(n-1). a(n) &gt; a(n-1) and a(n) is not == 0 (mod 10).
 * @author Sean A. Irvine
 */
public class A087590 extends A087586 {

  /** Construct the sequence. */
  public A087590() {
    super(Z.NINE);
  }
}
