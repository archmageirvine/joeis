package irvine.oeis.a065;

/**
 * A065285 The siteswap sequence (the deltas p[i]-i, i in ]-inf,+inf[, folded from Z to N, mapping 0-&gt;1, 1-&gt;2, -1-&gt;3, 2-&gt;4, -2-&gt;5, etc.) for A065284.
 * @author Gregory Morse
 */
public class A065285 extends A065267 {

  /** Construct the sequence. */
  public A065285() {
    super(new A065284());
  }
}
