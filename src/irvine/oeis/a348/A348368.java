package irvine.oeis.a348;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A348368 Numbers k such that w(k + w(k)) &lt; w(k), where w(k) is the binary weight of k, A000120(k).
 * @author Gregory Morse
 */
public class A348368 extends FilterSequence {

  /** Construct the sequence. */
  public A348368() {
    super(1, new A000027(), k -> k.add(k.bitCount()).bitCount() < k.bitCount());
  }
}
