package irvine.oeis.a135;

import irvine.oeis.FilterSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a002.A002473;
import irvine.oeis.a133.A133500;

/**
 * A135385 Fixed points of the map m -&gt; powertrain(m) (see A133500 for definition).
 * @author Gregory Morse
 */
public class A135385 extends FilterSequence {

  /** Construct the sequence. */
  public A135385() {
    super(1, new PrependSequence(new A002473(), 0), k -> k.equals(A133500.powertrain(k)));
  }
}
