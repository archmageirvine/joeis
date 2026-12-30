package irvine.oeis.a336;

/**
 * A336420 Irregular triangle read by rows where T(n,k) is the number of divisors of the n-th superprimorial A006939(n) with distinct prime multiplicities and k prime factors counted with multiplicity.
 * @author Gregory Morse
 */
public class A336420 extends A336498 {

  /** Construct the sequence. */
  public A336420() {
    super(0, Source.SUPERPRIMORIAL, true);
  }
}
