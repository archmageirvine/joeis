package irvine.oeis.a169;

import irvine.oeis.Combiner;
import irvine.oeis.a262.A262586;

/**
 * A169808 Array T(n,k) read by antidiagonals: T(n,k) is the number of [n,k]-triangulations in the plane, n &gt;= 0, k &gt;= 0.
 * @author Gregory Morse
 */
public class A169808 extends Combiner {

  /** Construct the sequence. */
  public A169808() {
    super(0, new A169809(), new A262586(), (a, b) -> a.add(b).divide2());
  }
}
