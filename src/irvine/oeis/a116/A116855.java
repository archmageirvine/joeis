package irvine.oeis.a116;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.a000.A000255;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.LambdaArray;

/**
 * A116855 Triangle read by rows, constructed from binomial transforms of prefixes of A000255 (see Comments for precise definition).
 * precise definition).
 * @author Gregory Morse
 */
public class A116855 extends LambdaArray {

  /** Construct the sequence. */
  public A116855() {
    this(MemorySequence.cachedSequence(new A000255()));
  }

  private A116855(final MemorySequence model) {
    super(1, (n, k) -> Integers.SINGLETON.sum(0, Math.min(n, k), j -> Binomial.binomial(n, j).multiply(model.a(j))));
  }
}
