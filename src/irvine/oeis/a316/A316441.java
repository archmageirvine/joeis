package irvine.oeis.a316;

import irvine.oeis.a339.A339846;
import irvine.oeis.a339.A339890;
import irvine.oeis.transform.TupleTransformSequence;

/**
 * A316441 a(n) = Sum (-1)^k where the sum is over all factorizations of n into factors &gt; 1 and k is the number of factors.
 * @author Gregory Morse
 */
public class A316441 extends TupleTransformSequence {

  /** Construct the sequence. */
  public A316441() {
    super(1, DEC, "", new A339846(), new A339890());
  }
}
