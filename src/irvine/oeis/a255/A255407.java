package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.LuckySieve;
import irvine.oeis.LudicSieve;
import irvine.oeis.a252.A252460;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A255407 Permutation of natural numbers: a(n) = A255127(A252460(n)).
 * @author Gregory Morse
 */
public class A255407 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A255407() {
    this(new LudicSieve());
  }

  private A255407(final LudicSieve ludic) {
    super(new A252460(), n -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      final Z[] rc = LuckySieve.cell(n.subtract(2));
      return ludic.a(rc[0].intValueExact(), rc[1]);
    });
  }
}
