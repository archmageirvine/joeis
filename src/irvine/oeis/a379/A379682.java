package irvine.oeis.a379;

import irvine.oeis.Combiner;
import irvine.oeis.InverseSequence;
import irvine.oeis.a003.A003963;
import irvine.oeis.a056.A056239;

/**
 * A379682 Least number whose prime indices have sum + product = n.
 * @author Gregory Morse
 */
public class A379682 extends InverseSequence {

  /** Construct the sequence. */
  public A379682() {
    super(1, 1, new Combiner(1, new A056239(), new A003963(), Combiner.ADD));
  }
}
