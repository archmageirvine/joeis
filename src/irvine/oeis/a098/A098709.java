package irvine.oeis.a098;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A098709
 * @author Gregory Morse
 */
public class A098709 extends LeastUnusedMultipleSequence {

  private final List<Z> mTerms = new ArrayList<>();

  /** Construct the sequence. */
  public A098709() {
    super(1);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    mTerms.add(j);
    final Z n = Z.valueOf(mTerms.size() + 1L);
    return multiple(Z.valueOf(mTerms.stream().filter(t -> t.gcd(n).isOne()).count()));
  }
}
