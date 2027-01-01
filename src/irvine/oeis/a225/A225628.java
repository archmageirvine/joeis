package irvine.oeis.a225;



/**
 * A225628 a(n) = lcm(A225627(n),p1,p2,...,pk) for such a partition {p1+p2+...+pk} of n which maximizes this value among all partitions of n.
 * @author Gregory Morse
 */
public class A225628 extends A225627 {

  /** Construct the sequence. */
  public A225628() {
    super(new A225627());
  }
}
