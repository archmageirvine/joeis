package irvine.oeis.a174;

/**
 * A174040 A triangle sequence of the form:q=3:t(n,m,q)=Sum[q^i*Floor[Eulerian[n + 1, m]/2^i], {i, 0, 10}].
 * @author Gregory Morse
 */
public class A174040 extends A174039 {

  /** Construct the sequence. */
  public A174040() {
    super(3);
  }
}
