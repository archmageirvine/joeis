package irvine.oeis.a129;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000027;

/**
 * A129679 Distance sequence of A129675: A129675(n)-n.
 * @author Gregory Morse
 */
public class A129679 extends Combiner {

  /** Construct the sequence. */
  public A129679() {
    super(1, new A129675(), new A000027(), SUBTRACT);
  }
}
