package irvine.oeis.a368;

import irvine.oeis.a001.A001650;
import irvine.oeis.a095.A095875;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A368874 a(n) is the number of points with integer coordinates located strictly between the parabolas y = n - x^2 and y = x^2 - n.
 * @author Gregory Morse
 */
public class A368874 extends PairTransformSequence {

  /** Construct the sequence. */
  public A368874() {
    super(1, new A001650(), new A095875(), (n, u, v) -> v.multiply(2).add(u));
  }
}
