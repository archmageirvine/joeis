package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.LabelledBlockCount;

/**
 * A362495 Total number of blocks containing at least one odd element and at least one even element in all partitions of [n].
 * @author Gregory Morse
 */
public class A362495 extends LambdaSequence {

  /** Construct the sequence. */
  public A362495() {
    super(0, n -> Functions.BELL.z(n + 1).subtract(Functions.BELL.z(n))
      .subtract(LabelledBlockCount.count(n, n / 2, 1, 1))
      .subtract(LabelledBlockCount.count(n, (n + 1) / 2, 1, 1)));
  }
}
