package irvine.oeis.a332;

import irvine.oeis.Combiner;
import irvine.oeis.a329.A329738;

/**
 * A332835 Number of compositions of n whose run-lengths are either weakly increasing or weakly decreasing.
 * @author Gregory Morse
 */
public class A332835 extends Combiner {

  /** Construct the sequence. */
  public A332835() {
    super(0, new A332836(), new A329738(), (a, b) -> a.multiply2().subtract(b));
  }
}
