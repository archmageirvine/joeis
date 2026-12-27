package irvine.oeis.a097;

/**
 * A097898 Triangle read by rows: T(n,k) is the number of permutations of [n] with k runs of length 1. For example, 457/3/26/1 has two runs of length 1: 3 and 1.
 * @author Gregory Morse
 */
public class A097898 extends A097592 {

  /** Construct the sequence. */
  public A097898() {
    super(k -> k == 1, 1);
  }
}
