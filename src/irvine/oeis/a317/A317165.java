package irvine.oeis.a317;

/**
 * A317165 Number of permutations of [n*(n+1)/2] with distinct lengths of increasing runs.
 * @author Gregory Morse
 */
public class A317165 extends A317166 {

  @Override
  protected int size(final int n) {
    return n * (n + 1) / 2;
  }
}
