package irvine.oeis.a121;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.a044.A044045;
import irvine.oeis.a045.A045903;
import irvine.oeis.a045.A045904;
import irvine.oeis.a045.A045905;

/**
 * A121178 Four-column table read by rows: number of nonisomorphic systems of catafusenes in an example (see Cyvin et al. (1994) for precise definition).
 * @author Gregory Morse
 */
public class A121178 extends InterleaveSequence {

  /** Construct the sequence. */
  public A121178() {
    super(1, new A044045().skip(), new A045903().skip(), new A045904().skip(), new A045905().skip());
  }
}
