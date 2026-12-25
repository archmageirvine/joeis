package irvine.oeis.a341;

import irvine.oeis.Combiner;
import irvine.oeis.a067.A067588;
import irvine.oeis.a116.A116676;

/**
 * A341497 Number of partitions of n with exactly one repeated part and that part is odd.
 * @author Gregory Morse
 */
public class A341497 extends Combiner {

  /** Construct the sequence. */
  public A341497() {
    super(0, new A067588(), new A116676(), (u, v) -> u.subtract(v).divide(2));
  }
}
