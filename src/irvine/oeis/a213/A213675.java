package irvine.oeis.a213;

import irvine.oeis.Combiner;
import irvine.oeis.a048.A048050;
import irvine.oeis.a216.A216982;

/**
 * A213675 a(n) = Chowla's function(n) + anti-Chowla's function(n).
 * @author Gregory Morse
 */
public class A213675 extends Combiner {

  /** Construct the sequence. */
  public A213675() {
    super(1, new A048050(), new A216982(), ADD);
  }
}
