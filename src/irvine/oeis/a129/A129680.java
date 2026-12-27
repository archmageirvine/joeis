package irvine.oeis.a129;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000027;

/**
 * A129680 Distance sequence of A129676: A129676(n)-n.
 * @author Gregory Morse
 */
public class A129680 extends Combiner {

  /** Construct the sequence. */
  public A129680() {
    super(1, new A129676(), new A000027(), SUBTRACT);
  }
}
