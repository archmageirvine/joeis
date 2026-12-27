package irvine.oeis.a129;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000027;

/**
 * A129678 Distance sequence of A129674: A129674(n)-n.
 * @author Gregory Morse
 */
public class A129678 extends Combiner {

  /** Construct the sequence. */
  public A129678() {
    super(1, new A129674(), new A000027(), SUBTRACT);
  }
}
