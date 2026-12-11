package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000079;
import irvine.oeis.closure.MultiplicativeClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A324927 Matula-Goebel numbers of rooted trees of depth 2. Numbers that are not powers of 2 but whose prime indices are all powers of 2.
 * @author Gregory Morse
 */
public class A324927 extends FilterSequence {

  /** Construct the sequence. */
  public A324927() {
    super(1, new MultiplicativeClosureSequence(1, new SimpleTransformSequence(new A000079(), Functions.PRIME::z)),
      n -> n.bitCount() != 1);
  }
}
