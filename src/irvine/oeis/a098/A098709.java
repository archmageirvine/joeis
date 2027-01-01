package irvine.oeis.a098;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A098709 a(1)=1; for n&gt;1, a(n) = smallest positive multiple of (number of terms of {a(1), a(2), ..., a(n-1)} that are coprime to n) that is not among previous terms of sequence.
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
