package irvine.oeis.a326;

import irvine.oeis.Combiner;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000070;
import irvine.oeis.a073.A073118;

/**
 * A326958 Total sum of noncomposite parts in all partitions of n.
 * @author Gregory Morse
 */
public class A326958 extends PrependSequence {

  /** Construct the sequence. */
  public A326958() {
    super(0, new Combiner(1, new A073118(), new A000070(), Combiner.ADD), 0);
  }
}
