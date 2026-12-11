package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000079;
import irvine.oeis.a056.A056239;
import irvine.oeis.closure.MultiplicativeClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A325092 Heinz numbers of integer partitions of powers of 2 into powers of 2.
 * @author Gregory Morse
 */
public class A325092 extends FilterSequence {

  /** Construct the sequence. */
  public A325092() {
    super(1, new MultiplicativeClosureSequence(1, new SimpleTransformSequence(new A000079(), Functions.PRIME::z)),
      n -> n.isOne() || new A056239().a(n).bitCount() == 1);
  }
}
