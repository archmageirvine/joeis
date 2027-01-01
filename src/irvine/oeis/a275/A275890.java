package irvine.oeis.a275;

import irvine.oeis.RunningCountSequence;

/**
 * A275890 a(n) is the number of i &lt;= n such that A065188(i) &gt;= i.
 * @author Gregory Morse
 */
public class A275890 extends RunningCountSequence {

  /** Construct the sequence. */
  public A275890() {
    super(1, A275884::new);
  }
}
