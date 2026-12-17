package irvine.oeis.a088;

import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002110;

/**
 * A088256 Primorial numbers k such that both k-1 and k+1 are prime.
 * @author Georg Fischer
 */
public class A088256 extends FilterSequence {

  /** Construct the sequence. */
  public A088256() {
    super(1, new A002110(), k -> k.subtract(1).isProbablePrime() && k.add(1).isProbablePrime());
  }
}
