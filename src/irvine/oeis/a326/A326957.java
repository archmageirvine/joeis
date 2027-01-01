package irvine.oeis.a326;

import irvine.oeis.Combiner;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000070;
import irvine.oeis.a037.A037032;

/**
 * A326957 Total number of noncomposite parts in all partitions of n.
 * @author Gregory Morse
 */
public class A326957 extends PrependSequence {

  /** Construct the sequence. */
  public A326957() {
    super(0, new Combiner(1, new A037032(), new A000070(), Combiner.ADD), 0);
  }
}
