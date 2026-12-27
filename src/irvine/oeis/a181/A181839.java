package irvine.oeis.a181;

import irvine.oeis.base.StrongCoprimeStatistics;

/**
 * A181839 Minimum of { k&lt;n | k&gt;0 is strong prime to n}, or zero if this set is empty.
 * @author Gregory Morse
 */
public class A181839 extends StrongCoprimeStatistics {

  /** Construct the sequence. */
  public A181839() {
    super(Mode.LEAST, false, 1);
  }
}
