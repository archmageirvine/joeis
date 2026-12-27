package irvine.oeis.a129;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000027;

/**
 * A129681 Distance sequence of A129677: A129677(n)-n.
 * @author Gregory Morse
 */
public class A129681 extends Combiner {

  /** Construct the sequence. */
  public A129681() {
    super(1, new A129677(), new A000027(), SUBTRACT);
  }
}
