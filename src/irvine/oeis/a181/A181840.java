package irvine.oeis.a181;

import irvine.oeis.base.StrongCoprimeStatistics;

/**
 * A181840 Maximum of { k&gt;0 | k&lt;n and k is strongly prime to n }, or zero if this set is empty.
 * @author Gregory Morse
 */
public class A181840 extends StrongCoprimeStatistics {

  /** Construct the sequence. */
  public A181840() {
    super(Mode.GREATEST, false, 1);
  }
}
